package com.ispc.goliath.model;

import com.ispc.goliath.data.entity.User;
import com.ispc.goliath.data.filter.UserFilter;
import com.ispc.slibrary.dto.Response;

public interface UserModel {

    public Response getUsers(UserFilter filter);

    public Response save(User user);

    public Response checkUsername(String username);

    public Response delete(User user);
    
}
