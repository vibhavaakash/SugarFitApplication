package sugar.fit.dao;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public class CustomRepositoryImpl<T> implements CustomRepository<T> {

    @PersistenceContext
    public EntityManager entityManager;

    private final Class<T> entityClass;

    public CustomRepositoryImpl(Class<T> clazz) {
        this.entityClass= clazz;
    }

    @Override
    public List<T> findByColumnValue(String columnName, Object columnValue) {
        System.out.println(entityClass.getSimpleName()+" "+entityClass.getName()+" "+entityClass.toString());
        return entityManager.createQuery(
                        "SELECT e FROM " + entityClass.getSimpleName() + " e WHERE e." + columnName + " = :columnValue", entityClass)
                .setParameter("columnValue", columnValue)
                .getResultList();
    }

    public void insert(Object row){
        entityManager.persist((T)row);
    }

    public void saveOrUpdate(Object row){
        entityManager.merge(row);
    }

    public T find(Long id){
       return entityManager.find(entityClass,id);
    }

}
