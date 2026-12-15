///usr/bin/env jbang "$0" "$@" ; exit $?
//JAVA 25
// Update the Quarkus version to what you want here or run jbang with
// `-Dquarkus.version=<version>` to override it.
//DEPS io.quarkus:quarkus-bom:${quarkus.version:4.0.2}@pom
//DEPS io.quarkus:quarkus-rest
// //DEPS io.quarkus:quarkus-smallrye-openapi
// //DEPS io.quarkus:quarkus-swagger-ui
//JAVAC_OPTIONS -parameters

import io.quarkus.runtime.Quarkus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/hello")
@ApplicationScoped
public class QuarkusRestExample {

    @GET
    public String sayHello() {
        return "Hello from Quarkus with jbang.dev";
    }

}
