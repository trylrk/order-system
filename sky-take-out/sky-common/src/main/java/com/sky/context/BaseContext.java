package com.sky.context;


/**
 * 基于ThreadLocal封装工具类，用于保存和获取当前登录用户id
 */
public class BaseContext {
    /**
     * 线程局部变量，用于存储当前登录用户的id
     */
    public static ThreadLocal<Long> threadLocal = new ThreadLocal<>();

    /**
     * 设置当前登录用户的id
     *
     * @param id
     */
    public static void setCurrentId(Long id) {
        /**
         * 设置当前登录用户的id
         *
         * @param id
         */
        threadLocal.set(id);
    }

    public static Long getCurrentId() {
        return threadLocal.get();
    }

    public static void removeCurrentId() {
        threadLocal.remove();
    }

}
