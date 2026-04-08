package com.xiaoniucr.service.impl;

import com.xiaoniucr.common.dto.LoginDto;
import com.xiaoniucr.common.vo.*;
import com.xiaoniucr.entity.Admin;
import com.xiaoniucr.entity.Employee;
import com.xiaoniucr.entity.Notice;
import com.xiaoniucr.entity.User;
import com.xiaoniucr.mapper.*;
import com.xiaoniucr.service.UserService;
import com.xiaoniucr.utils.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private AdminMapper adminMapper;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private EmployeeMapper employeeMapper;

    @Autowired
    private NoticeMapper noticeMapper;

    @Autowired
    private OrderMapper orderMapper;

    @Override
    public JSONReturn login(LoginDto loginDto, HttpSession session) {


        String captcha = session.getAttribute("captcha").toString();
        if(!loginDto.getCaptcha().equalsIgnoreCase(captcha)){
            return JSONReturn.failed("验证码错误！");
        }
        LoginVo loginVo = new LoginVo();
        Integer role = loginDto.getRole();
        if(role == 0){
            Admin admin = this.adminMapper.selectByUsername(loginDto.getUsername());
            if (admin == null) {
                return JSONReturn.failed("账户不存在！");
            }
            if (!admin.getPassword().equals(loginDto.getPassword())) {
                return JSONReturn.failed("密码错误！");
            }
            BeanUtils.copyProperties(admin, loginVo);
        }else if(role == 1){
            Employee employee = employeeMapper.selectByUsername(loginDto.getUsername());
            if (employee == null) {
                return JSONReturn.failed("账户不存在！");
            }
            if (!employee.getPassword().equals(loginDto.getPassword())) {
                return JSONReturn.failed("密码错误！");
            }
            if(employee.getChecked() == 0){
                return JSONReturn.failed("账号暂未审核，请耐心等待！");
            }
            if(employee.getChecked() == 2){
                return JSONReturn.failed("账号审核未通过，请联系管理员！");
            }
            if (employee.getStatus() != 0) {
                return JSONReturn.failed("账号已被冻结，请联系管理员！");
            }
            BeanUtils.copyProperties(employee, loginVo);
        }else{
            User user = userMapper.selectByUsername(loginDto.getUsername());
            if (user == null) {
                return JSONReturn.failed("账户不存在！");
            }
            if (!user.getPassword().equals(loginDto.getPassword())) {
                return JSONReturn.failed("密码错误！");
            }
            if (user.getStatus() != 0) {
                return JSONReturn.failed("账号已被冻结，请联系管理员！");
            }
            BeanUtils.copyProperties(user, loginVo);
        }
        loginVo.setRole(role);
        return JSONReturn.success("登录成功！",loginVo);
    }

    @Override
    public PageVo page(Map map) {
        List<User> list = userMapper.findList(map);
        Integer total = userMapper.findTotal(map);
        return new PageVo(total,list);
    }

    @Override
    public JSONReturn save(User user) {
        //用户名查询
        User exist = userMapper.selectByUsername(user.getUsername());
        if(exist != null){
            return JSONReturn.failed("用户名已存在，请重新输入！");
        }
        Date date = new Date();
        user.setCreateTime(date);
        user.setUpdateTime(date);
        user.setAmount(0.0);
        user.setStatus(0);
        //初始化性别
        user.setSex(0);
        userMapper.insert(user);
        return JSONReturn.success("注册成功！");
    }

    @Override
    public JSONReturn update(User user) {

        User u = userMapper.selectByPrimaryKey(user.getId());
        if(user.getUsername() != null && !u.getUsername().equals(user.getUsername())){
            User exist = userMapper.selectByUsername(user.getUsername());
            if(exist != null){
                return JSONReturn.failed("用户名已存在，请重新输入！");
            }
        }
        user.setUpdateTime(new Date());
        userMapper.updateByPrimaryKeySelective(user);
        return JSONReturn.success("更新成功！");
    }

    @Override
    public Integer del(Integer id) {
        return userMapper.deleteByPrimaryKey(id);
    }

    @Override
    public User selectById(Integer id) {
        return userMapper.selectByPrimaryKey(id);
    }

    @Override
    public CountVo count(Integer employeeId) {

        CountVo countVo = new CountVo();
        //最新2条公告
        List<Notice> noticeList = noticeMapper.findLatestList(2);
        //总用户数
        Integer totalUserNum = userMapper.countTotal();
        //总陪诊师数量
        Integer totalEmployeeNum = employeeMapper.countTotal();
        //总订单数
        Integer totalOrderNum = orderMapper.countTotal();
        //陪诊师统计
        List<EmployeeVo> employeeList = new ArrayList<>();
        employeeId = employeeId == -1 ? null : employeeId;
        for(int i=0; i<4; i++){
            String name;
            if(i == 0){
                name = "大专";
            }else if(i == 1){
                name = "本科";
            }else if(i == 2){
                name = "硕士";
            }else{
                name = "博士";
            }
            Integer totalNum = employeeMapper.countByEdu(i);
            EmployeeVo employeeVo = new EmployeeVo();
            employeeVo.setName(name);
            employeeVo.setValue(totalNum);
            employeeList.add(employeeVo);
        }
        //统计过去七天营业金额
        List<Double> amountList = new ArrayList<>();
        String[] days = DateUtils.getPast7Days();
        for(String day : days){
            Double totalAmount = orderMapper.sumByDate(employeeId,day + " 00:00:00", day + " 23:59:59");
            amountList.add(totalAmount == null ? 0.0  : totalAmount);
        }
        countVo.setTotalUserNum(totalUserNum);
        countVo.setTotalEmployeeNum(totalEmployeeNum);
        countVo.setTotalOrderNum(totalOrderNum);
        countVo.setEmployeeList(employeeList);
        countVo.setNoticeList(noticeList);
        countVo.setDayList(days);
        countVo.setAmountList(amountList);
        return countVo;
    }
}
