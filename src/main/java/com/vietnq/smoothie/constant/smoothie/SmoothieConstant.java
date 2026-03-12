package com.vietnq.smoothie.constant.smoothie;

public class SmoothieConstant {

    public static final String ROLE_USER = "ROLE_USER";
    // Error code
    public static final class ErrorCode {
        public static final String E0001 = "E0001"; // lỗi hệ thống
        public static final String E0002 = "E0002"; // sai username/email hoặc password
        public static final String E0003 = "E0003"; // tài khoản bị khóa
        public static final String E0004 = "E0004"; // tài khoản bị disable
        public static final String E0005 = "E0005"; // tài khoản hết hạn
        public static final String E0006 = "E0006"; // mật khẩu hết hạn
        public static final String E0007 = "E0007"; // request không hợp lệ
        public static final String E0008 = "E0008"; // email already exists
        public static final String E0009 = "E0009"; // username already exists
        public static final String E0010 = "E0010"; // phone number already exists
        public static final String E0011 = "E0011"; // role not found
        public static final String E0012 = "E0012"; // verify token invalid
        public static final String E0013 = "E0013"; // verify token expired
        public static final String E0014 = "E0014"; // account already verified
        public static final String E0015 = "E0015"; // invalid request
        public static final String E0016 = "E0016"; // confirm password not match
        public static final String E0017 = "E0017"; // user not found
        public static final String E0018 = "E0018"; // The old password must not be the same.
        public static final String E0019 = "E0019"; // nếu mật khẩu cũ không khớp với mật khẩu hiện tại
        public static final String E0020 = "E0020"; // lỗi khi gửi email
        public static final String E0021 = "E0021"; // mã otp đã vượt quá thời gian quy định
        public static final String E0022 = "E0022"; // role already exists
        public static final String E0023 = "E0023"; // role is in use
        public static final String E0024 = "E0024"; // role disabled
        public static final String E0025 = "E0025"; // role url already exists
        public static final String E0026 = "E0026"; // role url not found
        public static final String E0027 = "E0027"; // role menu already exists
        public static final String E0028 = "E0028"; // menu not found
        public static final String E0029 = "E0029"; // menu not found
        public static final String E0031 = "E0031"; // menu function not found
        public static final String E0032 = "E0032"; // menu function is in use
        public static final String E0033 = "E0033"; // role menu function not found
        public static final String E0034 = "E0034"; // role menu function is in use
        public static final String E0035 = "E0035"; // role menu function already exists
        public static final String E0067 = "E0067"; // bạn không có quyền thực hiện hành động này

        private ErrorCode() {
        }
    }

    // Warning code
    public static final class WarningCode {
        public static final String W0001 = "W0001";
        private WarningCode() {
        }
    }

    // Info code
    public static final class InfoCode {
        public static final String I0001 = "I0001";
        private InfoCode() {
        }
    }

    public static final class UsersManagement {
        public static final String USERS_MANAGEMENT = "usersManagement";
        public static final String MODE_GET_ALL = "getAllUsers";
        public static final String GET_ALL_USERS = "getAllUsers";
        private UsersManagement() {
        }
    }

    public static final class RoleManagement {
        public static final String ROLE_MANAGEMENT = "roleManagement";
        public static final String MODE_CU = "createOrUpdate";
        public static final String SAVE_ROLE = "saveRole";
        private RoleManagement() {
        }
    }
}
