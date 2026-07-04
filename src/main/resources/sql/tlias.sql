-- 部门表
create table if not exists dept
(
    id          int auto_increment comment 'ID' primary key,
    name        varchar(50) not null comment '部门名称',
    create_time datetime    null comment '创建时间',
    update_time datetime    null comment '修改时间'
) comment '部门表';

-- 员工表
create table if not exists emp
(
    id          int auto_increment comment 'ID' primary key,
    username    varchar(20)      null comment '用户名',
    password    varchar(32) default '123456' null comment '密码',
    name        varchar(10)      null comment '姓名',
    gender      tinyint          null comment '性别, 1:男, 2:女',
    phone       varchar(11)      null comment '手机号',
    job         tinyint          null comment '职位, 1:班主任,2:讲师,3:学工主管,4:教研主管,5:咨询师',
    salary      int              null comment '薪资',
    image       varchar(300)     null comment '头像',
    entry_date  date             null comment '入职日期',
    dept_id     int              null comment '关联的部门ID',
    create_time datetime         null comment '创建时间',
    update_time datetime         null comment '修改时间'
) comment '员工表';

-- 员工工作经历表
create table if not exists emp_expr
(
    id      int auto_increment comment 'ID' primary key,
    emp_id  int      null comment '员工ID',
    begin   date     null comment '开始时间',
    end     date     null comment '结束时间',
    company varchar(50) null comment '公司名称',
    job     varchar(50) null comment '职位'
) comment '员工工作经历';

-- 班级表
create table if not exists clazz
(
    id          int auto_increment comment 'ID' primary key,
    name        varchar(50)  not null comment '班级名称',
    room        varchar(20)  null comment '教室',
    begin_date  date         null comment '开课日期',
    end_date    date         null comment '结课日期',
    master_id   int          null comment '班主任ID',
    subject     tinyint      null comment '学科 (1:Java,2:前端,3:大数据,4:Python,5:Go,6:嵌入式)',
    status      tinyint      null comment '状态',
    create_time datetime     null comment '创建时间',
    update_time datetime     null comment '修改时间'
) comment '班级表';

-- 学生表
create table if not exists student
(
    id               int auto_increment comment 'ID' primary key,
    name             varchar(50)  not null comment '姓名',
    no               varchar(20)  null comment '学号',
    gender           tinyint      null comment '性别, 1:男, 2:女',
    phone            varchar(11)  null comment '手机号',
    id_card          varchar(20)  null comment '身份证号',
    is_college       tinyint default 0 null comment '是否在校 (1:是, 0:否)',
    address          varchar(255) default '' null comment '家庭地址',
    graduation_date  varchar(20)  default '' null comment '毕业日期',
    degree           tinyint      null comment '学历 (1:初中,2:高中,3:大专,4:本科,5:硕士,6:博士)',
    clazz_id         int          null comment '班级ID',
    violation_count  int default 0 null comment '违纪次数',
    violation_score  int default 0 null comment '违纪分数',
    violation_status tinyint default 0 null comment '违纪状态(保留)',
    create_time      datetime     null comment '创建时间',
    update_time      datetime     null comment '修改时间'
) comment '学生表';

-- 操作日志表
create table if not exists operate_log
(
    id              int auto_increment comment 'ID' primary key,
    operate_emp_id  int          null comment '操作人ID',
    operate_time    datetime     null comment '操作时间',
    class_name      varchar(255) null comment '类名',
    method_name     varchar(255) null comment '方法名',
    method_params   varchar(1024) null comment '方法参数',
    return_value    varchar(1024) null comment '返回值',
    cost_time       bigint       null comment '耗时(ms)',
    operate_emp_name varchar(50) null comment '操作人姓名'
) comment '操作日志表';

-- 课程表
create table if not exists course
(
    id           int auto_increment comment 'ID' primary key,
    name         varchar(50)  not null comment '课程名称',
    clazz_id     int          null comment '班级ID',
    teacher_id   int          null comment '讲师ID',
    subject      tinyint      null comment '学科 (1:Java,2:前端,3:大数据,4:Python,5:Go,6:嵌入式)',
    weekday      tinyint      null comment '星期 (1:周一~7:周日)',
    lesson_start tinyint      null comment '开始节次',
    lesson_end   tinyint      null comment '结束节次',
    room         varchar(20)  null comment '教室',
    begin_date   date         null comment '开课日期',
    end_date     date         null comment '结课日期',
    status       tinyint      null comment '状态 (0:未开始,1:进行中,2:已结束)',
    create_time  datetime     null comment '创建时间',
    update_time  datetime     null comment '修改时间'
) comment '课程表';

-- 测试管理员
insert ignore into emp(username, password, name) values('admin', '123456', '管理员');
