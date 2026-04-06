package configs;

import jakarta.annotation.Resource;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.logging.Logger;

@ApplicationScoped
public class ProducerResources {

    @Resource(name = "jdbc/mysqlDB")
    private DataSource ds;

    @Produces
    @RequestScoped
    @MysqlConn
    public Connection produceConnection() throws SQLException {
        System.out.println(">>> PRODUCTOR DE CONNECTION LLAMADO <<<");
        return ds.getConnection();
    }

    @Produces
    public Logger produceLogger() {
        return Logger.getLogger("TaskWebLogger");
    }

    public void closeConnection(@Disposes @MysqlConn Connection conn) throws SQLException {
        conn.close();
        System.out.println(">>> CONEXIÓN CERRADA <<<");
    }
}