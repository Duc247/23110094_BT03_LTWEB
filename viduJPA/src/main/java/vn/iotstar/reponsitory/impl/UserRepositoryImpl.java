package vn.iotstar.reponsitory.impl;

import vn.iotstar.reponsitory.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;
import jakarta.persistence.Query;
import vn.iotstar.config.JPAConfig;
import vn.iotstar.entity.User;



public class UserRepositoryImpl implements UserRepository {

    @Override
    public List<User> findAll() {
        EntityManager em = JPAConfig.getEntityManager();
        try {
        	//Query JPQL "SELECT u FROM User u" chuẩn
            String jpql = "SELECT u FROM User u";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void insert(User user) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void update(User user) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(user);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public void delete(User user) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            em.getTransaction().begin();

            User u = em.find(User.class, user.getId());
            if (u != null) {
                em.remove(u);
            }

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    @Override
    public User findById(int id) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<User> findByCategoryId(int categoryId) {
        EntityManager em = JPAConfig.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u WHERE u.category.id = :categoryId";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("categoryId", categoryId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public List<User> findByFullname(String fullname) {
    	EntityManager em = JPAConfig.getEntityManager();
        try {
            String jpql = "SELECT u FROM User u WHERE u.fullname LIKE :fullname";
            TypedQuery<User> query = em.createQuery(jpql, User.class);
            query.setParameter("fullname", "%" + fullname + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public int count() {
        EntityManager em = JPAConfig.getEntityManager();
        		try {
            String jpql = "SELECT COUNT(u) FROM User u";
            Query query = em.createQuery(jpql);
            return ((Long) query.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }

	@Override
	public boolean existsUsername(String username) {
	    EntityManager em = JPAConfig.getEntityManager();
	    try {
	        String jpql = "SELECT COUNT(u) FROM User u WHERE u.username = :username";
	        TypedQuery<Long> query = em.createQuery(jpql, Long.class);
	        query.setParameter("username", username);

	        return query.getSingleResult() > 0;
	    } finally {
	        em.close();
	    }
	}


	@Override
	public boolean existsEmail(String email) {
		   EntityManager em = JPAConfig.getEntityManager();
		    try {
		        String jpql = "SELECT COUNT(u) FROM User u WHERE u.email = :email";
		        TypedQuery<Long> query = em.createQuery(jpql, Long.class);
		        query.setParameter("email", email);
		        return query.getSingleResult() > 0;
		    } finally {
		        em.close();
		    }
	}

	@Override
	public boolean existsPhone(String phone) {
		EntityManager em = JPAConfig.getEntityManager();
	    try {
	        String jpql = "SELECT COUNT(u) FROM User u WHERE u.phone = :phone";
	        TypedQuery<Long> query = em.createQuery(jpql, Long.class);
	        query.setParameter("phone", phone);
	        return query.getSingleResult() > 0;
	    } finally {
	        em.close();
	    }
	}

	@Override
	public User findByEmail(String email) {
		 EntityManager em = JPAConfig.getEntityManager();
		    try {
		        String jpql = "SELECT u FROM User u WHERE u.email = :email";
		        TypedQuery<User> query = em.createQuery(jpql, User.class);
		        query.setParameter("email", email);

		        List<User> results = query.getResultList();
		        return results.isEmpty() ? null : results.get(0);
		    } finally {
		        em.close();
		    }
	}

	@Override
	public boolean resetMatKhau(String username, String password) {
		  EntityManager em = JPAConfig.getEntityManager();

		    try {
		        em.getTransaction().begin();
		        String jpql = "UPDATE User u SET u.password = :password WHERE u.username = :username";
		        Query query = em.createQuery(jpql);
		        query.setParameter("password", password);
		        query.setParameter("username", username);

		        int rows = query.executeUpdate();
		        em.getTransaction().commit();

		        return rows > 0;
		    } catch (Exception e) {
		        e.printStackTrace();
		        if (  em.getTransaction().isActive())   em.getTransaction().rollback();
		        return false;
		    } finally {
		        em.close();
		    }
	}
    
  
    
}
    