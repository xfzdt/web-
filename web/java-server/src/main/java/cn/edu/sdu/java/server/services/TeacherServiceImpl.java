package cn.edu.sdu.java.server.services;

import cn.edu.sdu.java.server.models.Person;
import cn.edu.sdu.java.server.models.Teacher;
import cn.edu.sdu.java.server.payload.request.DataRequest;
import cn.edu.sdu.java.server.payload.response.DataResponse;
import cn.edu.sdu.java.server.repositorys.PersonRepository;
import cn.edu.sdu.java.server.repositorys.TeacherRepository;
import cn.edu.sdu.java.server.services.TeacherService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Override
    @Transactional
    public DataResponse teacherAdd(DataRequest dataRequest) {
        DataResponse response = new DataResponse();
        try {
            Map<String, Object> data = dataRequest.getData();
            Map<String, Object> form = (Map<String, Object>) data.get("form");
            Map<String, Object> personForm = (Map<String, Object>) form.get("person");

            if (form == null || personForm == null) {
                response.setCode(-1);
                response.setMsg("表单数据不能为空");
                return response;
            }

            // 1. 检查工号是否已存在
            String num = (String) personForm.get("num");
            if (num == null || num.trim().isEmpty()) {
                response.setCode(-1);
                response.setMsg("工号不能为空");
                return response;
            }

            Optional<Person> existingPerson = personRepository.findByNum(num);
            if (existingPerson.isPresent()) {
                response.setCode(-1);
                response.setMsg("工号已存在");
                return response;
            }

            // 2. 创建 Person 记录
            Person person = new Person();
            person.setNum(num.trim());
            person.setName((String) personForm.get("name"));
            person.setDept((String) personForm.get("dept"));
            person.setCard((String) personForm.get("card"));
            person.setGender((String) personForm.get("gender"));
            person.setBirthday((String) personForm.get("birthday"));
            person.setEmail((String) personForm.get("email"));
            person.setPhone((String) personForm.get("phone"));
            person.setAddress((String) personForm.get("address"));
            person.setType("2"); // 设置人员类型为教师

            Person savedPerson = personRepository.save(person);
            System.out.println("创建Person记录成功，personId: " + savedPerson.getPersonId());

            // 3. 创建 Teacher 记录
            Teacher teacher = new Teacher();
            teacher.setPersonId(savedPerson.getPersonId());
            teacher.setTitle((String) form.get("title"));
            teacher.setDegree((String) form.get("degree"));

            Teacher savedTeacher = teacherRepository.save(teacher);
            System.out.println("创建Teacher记录成功，personId: " + savedTeacher.getPersonId());

            response.setCode(0);
            response.setMsg("添加教师成功");
            response.setData(savedPerson.getPersonId());

        } catch (Exception e) {
            response.setCode(-1);
            response.setMsg("添加教师失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }

    @Override
    public DataResponse getTeacherList(DataRequest dataRequest) {
        DataResponse response = new DataResponse();
        try {
            List<Teacher> teachers = teacherRepository.findAll();
            System.out.println("从数据库获取到 " + teachers.size() + " 条教师记录");

            // 转换为前端需要的格式
            List<Map<String, Object>> resultList = teachers.stream().map(teacher -> {
                Map<String, Object> teacherMap = new HashMap<>();
                teacherMap.put("personId", teacher.getPersonId());
                teacherMap.put("title", teacher.getTitle());
                teacherMap.put("degree", teacher.getDegree());

                if (teacher.getPerson() != null) {
                    Map<String, Object> personMap = new HashMap<>();
                    personMap.put("personId", teacher.getPerson().getPersonId());
                    personMap.put("num", teacher.getPerson().getNum());
                    personMap.put("name", teacher.getPerson().getName());
                    personMap.put("dept", teacher.getPerson().getDept());
                    personMap.put("card", teacher.getPerson().getCard());
                    personMap.put("gender", teacher.getPerson().getGender());
                    personMap.put("birthday", teacher.getPerson().getBirthday());
                    personMap.put("email", teacher.getPerson().getEmail());
                    personMap.put("phone", teacher.getPerson().getPhone());
                    personMap.put("address", teacher.getPerson().getAddress());
                    teacherMap.put("person", personMap);

                    System.out.println("教师 " + teacher.getPersonId() + " 的性别: " + teacher.getPerson().getGender());
                }

                return teacherMap;
            }).toList();

            response.setCode(0);
            response.setMsg("获取教师列表成功");
            response.setData(resultList);

        } catch (Exception e) {
            response.setCode(-1);
            response.setMsg("获取教师列表失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }

    @Override
    @Transactional
    public DataResponse teacherDelete(DataRequest dataRequest) {
        DataResponse response = new DataResponse();
        try {
            Map<String, Object> data = dataRequest.getData();
            Integer personId = (Integer) data.get("personId");

            if (personId == null) {
                response.setCode(-1);
                response.setMsg("personId不能为空");
                return response;
            }

            // 检查教师是否存在
            if (!teacherRepository.existsById(personId)) {
                response.setCode(-1);
                response.setMsg("教师不存在");
                return response;
            }

            // 删除教师记录
            teacherRepository.deleteById(personId);
            // 删除人员记录
            personRepository.deleteById(personId);

            response.setCode(0);
            response.setMsg("删除教师成功");

        } catch (Exception e) {
            response.setCode(-1);
            response.setMsg("删除教师失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }

    @Override
    public DataResponse getTeacherInfo(DataRequest dataRequest) {
        DataResponse response = new DataResponse();
        try {
            Map<String, Object> data = dataRequest.getData();
            Integer personId = (Integer) data.get("personId");

            if (personId == null) {
                response.setCode(-1);
                response.setMsg("personId不能为空");
                return response;
            }

            Optional<Teacher> teacherOpt = teacherRepository.findById(personId);
            if (teacherOpt.isPresent()) {
                Teacher teacher = teacherOpt.get();

                // 转换为前端需要的格式
                Map<String, Object> teacherMap = new HashMap<>();
                teacherMap.put("personId", teacher.getPersonId());
                teacherMap.put("title", teacher.getTitle());
                teacherMap.put("degree", teacher.getDegree());

                if (teacher.getPerson() != null) {
                    Map<String, Object> personMap = new HashMap<>();
                    personMap.put("personId", teacher.getPerson().getPersonId());
                    personMap.put("num", teacher.getPerson().getNum());
                    personMap.put("name", teacher.getPerson().getName());
                    personMap.put("dept", teacher.getPerson().getDept());
                    personMap.put("card", teacher.getPerson().getCard());
                    personMap.put("gender", teacher.getPerson().getGender());
                    personMap.put("birthday", teacher.getPerson().getBirthday());
                    personMap.put("email", teacher.getPerson().getEmail());
                    personMap.put("phone", teacher.getPerson().getPhone());
                    personMap.put("address", teacher.getPerson().getAddress());
                    teacherMap.put("person", personMap);

                    System.out.println("获取教师信息 - 性别: " + teacher.getPerson().getGender());
                }

                response.setCode(0);
                response.setMsg("获取教师信息成功");
                response.setData(teacherMap);
            } else {
                response.setCode(-1);
                response.setMsg("教师不存在");
            }

        } catch (Exception e) {
            response.setCode(-1);
            response.setMsg("获取教师信息失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }

    @Override
    @Transactional
    public DataResponse teacherEditSave(DataRequest dataRequest) {
        DataResponse response = new DataResponse();
        try {
            Map<String, Object> data = dataRequest.getData();
            Integer personId = (Integer) data.get("personId");
            Map<String, Object> form = (Map<String, Object>) data.get("form");
            Map<String, Object> personForm = (Map<String, Object>) form.get("person");

            if (personId == null) {
                response.setCode(-1);
                response.setMsg("personId不能为空");
                return response;
            }

            if (form == null || personForm == null) {
                response.setCode(-1);
                response.setMsg("表单数据不能为空");
                return response;
            }

            // 1. 检查工号是否重复（排除当前编辑的教师）
            String newNum = (String) personForm.get("num");
            Optional<Person> existingPerson = personRepository.findByNum(newNum);
            if (existingPerson.isPresent() && !existingPerson.get().getPersonId().equals(personId)) {
                response.setCode(-1);
                response.setMsg("工号已存在");
                return response;
            }

            // 2. 更新 Person 记录
            Optional<Person> personOpt = personRepository.findById(personId);
            if (personOpt.isPresent()) {
                Person person = personOpt.get();
                person.setNum(newNum);
                person.setName((String) personForm.get("name"));
                person.setDept((String) personForm.get("dept"));
                person.setCard((String) personForm.get("card"));
                person.setGender((String) personForm.get("gender"));
                person.setBirthday((String) personForm.get("birthday"));
                person.setEmail((String) personForm.get("email"));
                person.setPhone((String) personForm.get("phone"));
                person.setAddress((String) personForm.get("address"));
                personRepository.save(person);
                System.out.println("更新Person记录，性别设置为: " + person.getGender());
            } else {
                response.setCode(-1);
                response.setMsg("人员信息不存在");
                return response;
            }

            // 3. 更新 Teacher 记录
            Optional<Teacher> teacherOpt = teacherRepository.findById(personId);
            if (teacherOpt.isPresent()) {
                Teacher teacher = teacherOpt.get();
                teacher.setTitle((String) form.get("title"));
                teacher.setDegree((String) form.get("degree"));
                teacherRepository.save(teacher);
            } else {
                response.setCode(-1);
                response.setMsg("教师信息不存在");
                return response;
            }

            response.setCode(0);
            response.setMsg("保存教师信息成功");
            response.setData(personId);

        } catch (Exception e) {
            response.setCode(-1);
            response.setMsg("保存教师信息失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }
    // 在 TeacherServiceImpl.java 中添加分页查询方法
    @Override
    public DataResponse getTeacherPageData(DataRequest dataRequest) {
        DataResponse response = new DataResponse();
        try {
            Map<String, Object> data = dataRequest.getData();
            String numName = (String) data.get("numName");
            String dept = (String) data.get("dept");
            Integer currentPage = (Integer) data.get("currentPage");
            Integer pageSize = (Integer) data.get("pageSize");

            if (currentPage == null || pageSize == null) {
                response.setCode(-1);
                response.setMsg("分页参数不能为空");
                return response;
            }

            // 获取所有教师数据
            List<Teacher> allTeachers = teacherRepository.findAll();

            // 过滤数据
            List<Teacher> filteredTeachers = allTeachers.stream()
                    .filter(teacher -> {
                        if (teacher.getPerson() == null) return false;

                        boolean match = true;
                        if (numName != null && !numName.trim().isEmpty()) {
                            String searchNumName = numName.trim().toLowerCase();
                            match = teacher.getPerson().getNum().toLowerCase().contains(searchNumName) ||
                                    teacher.getPerson().getName().toLowerCase().contains(searchNumName);
                        }
                        if (match && dept != null && !dept.trim().isEmpty()) {
                            match = teacher.getPerson().getDept() != null &&
                                    teacher.getPerson().getDept().toLowerCase().contains(dept.trim().toLowerCase());
                        }
                        return match;
                    })
                    .toList();

            // 分页处理
            int total = filteredTeachers.size();
            int start = (currentPage - 1) * pageSize;
            int end = Math.min(start + pageSize, total);

            List<Teacher> pageTeachers = filteredTeachers.subList(start, end);

            // 转换为前端需要的格式
            List<Map<String, Object>> resultList = pageTeachers.stream().map(teacher -> {
                Map<String, Object> teacherMap = new HashMap<>();
                teacherMap.put("personId", teacher.getPersonId());
                teacherMap.put("title", teacher.getTitle());
                teacherMap.put("degree", teacher.getDegree());

                if (teacher.getPerson() != null) {
                    Map<String, Object> personMap = new HashMap<>();
                    personMap.put("personId", teacher.getPerson().getPersonId());
                    personMap.put("num", teacher.getPerson().getNum());
                    personMap.put("name", teacher.getPerson().getName());
                    personMap.put("dept", teacher.getPerson().getDept());
                    personMap.put("card", teacher.getPerson().getCard());
                    personMap.put("gender", teacher.getPerson().getGender());
                    personMap.put("birthday", teacher.getPerson().getBirthday());
                    personMap.put("email", teacher.getPerson().getEmail());
                    personMap.put("phone", teacher.getPerson().getPhone());
                    personMap.put("address", teacher.getPerson().getAddress());
                    teacherMap.put("person", personMap);

                    System.out.println("教师 " + teacher.getPersonId() + " - 工号: " + teacher.getPerson().getNum() +
                            ", 姓名: " + teacher.getPerson().getName() +
                            ", 性别: " + teacher.getPerson().getGender());
                }

                return teacherMap;
            }).toList();

            Map<String, Object> resultData = new HashMap<>();
            resultData.put("list", resultList);
            resultData.put("total", total);

            response.setCode(0);
            response.setMsg("获取教师分页数据成功");
            response.setData(resultData);

        } catch (Exception e) {
            response.setCode(-1);
            response.setMsg("获取教师分页数据失败: " + e.getMessage());
            e.printStackTrace();
        }
        return response;
    }
}