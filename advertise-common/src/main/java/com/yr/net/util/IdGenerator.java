package com.yr.net.util;

/**
 * @author dengbp
 * @ClassName IdGenerator
 * @Description TODO
 * @date 2019/2/19 11:22 AM
 */
public interface IdGenerator {

     Long getId(String seqName);

     void initVal(Long val);

     void updateVal(Long val);
}
