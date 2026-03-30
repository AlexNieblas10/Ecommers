package com.ecommerce.bo;

import com.ecommerce.dao.impl.ResenaDAOImpl;
import com.ecommerce.dao.interfaces.IResenaDAO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.exception.DAOException;
import com.ecommerce.model.Resena;

import java.util.List;

public class ResenaBO {

    private IResenaDAO resenaDAO;

    public ResenaBO() {
        this.resenaDAO = new ResenaDAOImpl();
    }

    public List<Resena> listarTodas() throws BusinessException {
        try {
            return resenaDAO.findAll();
        } catch (DAOException e) {
            throw new BusinessException("Error al obtener lista de reseñas", e);
        }
    }

    public void eliminarResena(int id) throws BusinessException {
        try {
            Resena resena = resenaDAO.findById(id);
            if (resena == null) {
                throw new BusinessException("Reseña no encontrada");
            }

            resenaDAO.delete(id);

        } catch (DAOException e) {
            throw new BusinessException("Error al eliminar reseña", e);
        }
    }

    public int contarResenas() throws BusinessException {
        try {
            return resenaDAO.countAll();
        } catch (DAOException e) {
            throw new BusinessException("Error al contar reseñas", e);
        }
    }
}
