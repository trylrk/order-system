package com.sky.interceptor;

import com.sky.constant.JwtClaimsConstant;
import com.sky.context.BaseContext;
import com.sky.properties.JwtProperties;
import com.sky.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * jwt令牌校验的拦截器
 * 校验规则：
 * 1、如果是登录操作，直接放行
 * 2、如果不是登录操作，从请求头中获取令牌，校验令牌
 * 3、校验通过，放行
 * 4、校验失败，响应401状态码
 */
@Component
@Slf4j
public class JwtTokenUserInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 校验jwt
     *
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        //获取当前线程id
        System.out.println("当前线程id：" + Thread.currentThread().getId());

        //判断当前拦截到的是Controller的方法还是其他资源
        if (!(handler instanceof HandlerMethod)) {
            //当前拦截到的不是动态方法，直接放行
            return true;
        }

        //1、从请求头中获取令牌
        String token = request.getHeader(jwtProperties.getUserTokenName());

        //2、校验令牌
        try {
            log.info("jwt校验:{}", token);
            Claims claims = JwtUtil.parseJWT(jwtProperties.getUserSecretKey(), token);
            // 打印 claims 完整内容，确认是否包含 "userId" 键
            log.info("Token 解析后的 claims：{}", claims);

            // 获取 userId 并打印实际值
            Object userIdObj = claims.get(JwtClaimsConstant.USER_ID); // 先获取 Object 类型
            log.info("从 claims 中获取的 userId 值：{}，类型：{}", userIdObj, userIdObj.getClass().getName());

            Long userId = Long.valueOf(userIdObj.toString());
            log.info("当前用户id：{}", userId); // 修正占位符
            BaseContext.setCurrentId(userId);
            return true;
        }
        catch (Exception ex) {
            // 打印异常类型、消息和完整堆栈
            log.error("Token 解析失败！异常类型：{}，消息：{}", ex.getClass().getSimpleName(), ex.getMessage(), ex);
            response.setStatus(401);
            return false;
        }
    }
}
