package eredua.beans;

import java.io.Serializable;

import businessLogic.BLFacade;
import businessLogic.BLFacadeImplementation;
import DataAccess.HibernateDataAccess;

public class FacadeBean implements Serializable{
	private static final long serialVersionUID = 1L;
private static FacadeBean singleton = new FacadeBean( );
private static BLFacade facadeInterface;
private FacadeBean() {
}

public static BLFacade getBusinessLogic() {
    if (facadeInterface == null) {
        try {
            HibernateDataAccess dataAccess = new HibernateDataAccess();
            facadeInterface = new BLFacadeImplementation(dataAccess);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    return facadeInterface;
}
}
