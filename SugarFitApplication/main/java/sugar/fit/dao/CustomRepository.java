package sugar.fit.dao;

import java.util.List;

public interface CustomRepository<T> {
    List<T> findByColumnValue(String columnName, Object columnValue);

    void insert(Object row);

    void saveOrUpdate(Object row);
}
