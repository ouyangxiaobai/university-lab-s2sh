package com.longIt.utils;

import com.opensymphony.xwork2.ActionContext;
import com.longIt.model.User;
import org.apache.commons.collections.map.HashedMap;

import java.io.IOException;
import java.util.Map;


public class UserUtils {

	public static User getUser(){
        User user = (User) ActionContext.getContext().getSession().get("user");
           
        return user;
    }
}
