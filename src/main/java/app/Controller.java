package app;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import io.jooby.Context;
import io.jooby.FileDownload;
import io.jooby.annotation.*;

@Path("/")
public class Controller {

  @GET
  public FileDownload sayHi(Context ctx) throws IOException {
    java.nio.file.Path path = Paths.get("test.txt");
    Files.writeString(path, "Hello, World!");

    ctx.onComplete(ignored -> {
      try {
        Files.delete(path);
      } catch (IOException e) {
        e.printStackTrace();
      }
    });

    return FileDownload.build(path).attachment();
  }
}
