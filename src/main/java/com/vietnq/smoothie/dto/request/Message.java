package com.vietnq.smoothie.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Message implements Serializable {
    private static final long serialVersionUID = -4093109572063615897L;

    private String code;
    private MessageTye messageType = MessageTye.ERROR;

    public enum  MessageTye {
        ERROR("1"), WARNING("2"), INFO("3");

        private String value;

        MessageTye(String value) {
            this.setValue(value);
        }

        public String getValue() {
            return value;
        }

        public void setValue(String value) {
            this.value = value;
        }
    }
}
