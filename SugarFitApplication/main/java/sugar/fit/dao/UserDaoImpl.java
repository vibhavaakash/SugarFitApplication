package sugar.fit.dao;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import sugar.fit.model.UserRequest;

@Repository
@Lazy
public class UserDaoImpl  extends CustomRepositoryImpl<UserRequest> implements UserDao{
    public UserDaoImpl(Class<UserRequest> clazz) {
        super(clazz);
    }
}
