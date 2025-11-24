package extension;

import extension.CrudRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public abstract class AbstractCrudRepository<T, ID> implements CrudRepository<T, ID> {

    protected final EntityManager entityManager;
    private final Class<T> entityClass;

    public AbstractCrudRepository(EntityManager entityManager, Class<T> entityClass) {
        this.entityManager = entityManager;
        this.entityClass = entityClass;
    }

    @Override
    public T findById(ID id) {
        return entityManager.find(entityClass, id);
    }

    @Override
    public List<T> findAll() {
        String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
        return entityManager.createQuery(jpql, entityClass).getResultList();
    }

    @Override
    public void save(T entity) {
        entityManager.persist(entity); // Không begin/commit
    }

    @Override
    public void update(T entity) {
        entityManager.merge(entity); // Không begin/commit
    }

    @Override
    public void delete(ID id) {
        T entity = entityManager.find(entityClass, id);
        if (entity != null) {
            entityManager.remove(entity);
        }
    }
}
