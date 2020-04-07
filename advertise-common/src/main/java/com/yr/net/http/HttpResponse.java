package com.yr.net.http;

import java.io.Serializable;

/**
 * AJAX返回信息
 * All rights Reserved, Designed By HQYG
 * <pre>
 * Copyright:  Copyright(C) 2018
 * Company:    HQYG.
 * @Author:     dengbp
 * @CreateDate: 2018/5/4
 * </pre>
 * <p>
 * </p>
 */
public class HttpResponse implements Serializable {

    /**
     * 状态编码 200:成功；00N:对应失败业务码
     */
    private String code;

    /**
     * 状态对应的描述
     */
    private String msg;

    /**
     * 需要返回的信息
     */
    private Object result;

    private transient boolean flag = false;

    private static final String SUCCESS = "200";
    private static final String FAIL = "400";

    private HttpResponse() {
    }


    public boolean isFlag() {
        return flag;
    }

    public HttpResponse setFlag(boolean flag) {
        this.flag = flag;
        return this;
    }

    public static HttpResponse success(){
        HttpResponse rpcResponse = new HttpResponse();
        rpcResponse.setCode(SUCCESS);
        return rpcResponse;
    }

    public static HttpResponse fail(String errorCode){
        HttpResponse rpcResponse = new HttpResponse();
        rpcResponse.setCode(errorCode);
        return rpcResponse;
    }

    public static HttpResponse fail(){
        HttpResponse rpcResponse = new HttpResponse();
        rpcResponse.setCode(FAIL);
        return rpcResponse;
    }

    public String getCode() {
        return code;
    }

    public HttpResponse setCode(String code) {
        this.code = code;
        return this;
    }

    public String getMsg() {
        return msg;
    }

    public HttpResponse setMsg(String msg) {
        this.msg = msg;
        return this;
    }

    public Object getResult() {
        return result;
    }

    public HttpResponse setResult(Object result) {
        this.result = result;
        return this;
    }
}
