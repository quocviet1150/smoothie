package com.vietnq.smoothie.controller;

import com.vietnq.smoothie.constant.smoothie.SmoothieConstant;
import com.vietnq.smoothie.dto.reponse.Response;
import com.vietnq.smoothie.dto.request.Message;
import com.vietnq.smoothie.exception.SmoothieException;
import com.vietnq.smoothie.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseRestController {
    private Logger logger;

    @Autowired
    protected RoleService roleService;

    public BaseRestController() {
        logger = LoggerFactory.getLogger(this.getClass());
    }

    @FunctionalInterface
    protected interface RestProcessor {
        Response process() throws Exception;
    }

    protected Response success(String key, Object data) {
        Response response = new Response();
        Map<String, Object> outputInfo = new HashMap<>();
        List<Message> messages = new ArrayList<>();

        response.setResult(true);
        outputInfo.put(key, data);
        if (data != null) {
            response.setOutputInfo(outputInfo);
        }
        response.setMessages(messages);

        return response;
    }

    protected Response error(String code) {
        Response response = new Response();
        List<Message> messages = new ArrayList<>();

        response.setResult(false);
        messages.add(new Message(code, Message.MessageTye.ERROR));

        response.setMessages(messages);

        return response;
    }

    protected Response getRestResponse(String menuCode,
                                       String functionCode,
                                       RestProcessor processor) {
        try {
            roleService.checkPermissionMenuFunctionByMenuCode(getCurrentUserId(), menuCode, functionCode);
            return processor.process();
        } catch (SmoothieException e) {
            logger.error("Business error: {}", e.getMessage());
            return error(e.getErrorCode());
        } catch (Exception e) {
            logger.error("System error: {}", e.getMessage(), e);
            return error(SmoothieConstant.ErrorCode.E0001);
        }
    }

    protected Long getCurrentUserId() throws SmoothieException {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getDetails() == null) {
            throw new SmoothieException(SmoothieConstant.ErrorCode.E0001);
        }
        Object details = authentication.getDetails();
        if (details instanceof Long) {
            return (Long) details;
        }
        throw new SmoothieException(SmoothieConstant.ErrorCode.E0001);
    }
}
