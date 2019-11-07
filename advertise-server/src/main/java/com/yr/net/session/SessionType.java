package com.yr.net.session;

/**
 * @author dengbp
 * @ClassName SessionType
 * @Description session分类
 * @date 2019/1/16 2:07 PM
 */
public enum SessionType {

    Device(0, "设备"),
    WebChat(1, "小程序");

    SessionType(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public static SessionType getById(Integer id){
        if(id == null){
            return null;
        }
        for(SessionType e : SessionType.values()){
            if(e.getId().equals(id)){
                return e;
            }
        }
        return null;
    }

    /**
     * 根据Code获取Value
     *
     * @param code 键
     * @return 值
     */
    public static String getDescByCode(Integer code)
    {
        for(SessionType enums : SessionType.values())
        {
            if(enums.id.equals(code))
            {
                return enums.name;
            }
        }
        return code + "未定义";
    }
    private Integer id;

    private String name;

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
