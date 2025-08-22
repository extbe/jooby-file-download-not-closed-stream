package app;

import io.jooby.Jooby;
import io.jooby.netty.NettyServer;

public class App extends Jooby {

  {
    mvc(new Controller_());
  }

  public static void main(final String[] args) {
    runApp(args, new NettyServer(), App::new);
  }
}
