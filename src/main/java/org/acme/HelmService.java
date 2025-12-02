package org.acme;

import com.marcnuri.helm.jni.NativeLibrary;
import io.quarkus.logging.Log;
import io.quarkus.runtime.Startup;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class HelmService {
  @Startup
  void init() {
    Log.info("Get instance");
    final var instance = NativeLibrary.getInstance();
    Log.info("Get instance: " + instance);

    Log.info("Load instance");
    final var load = instance.load();
    Log.info("Load instance: " + load);

    Log.info("Version call");
    final var version = load.Version();
    Log.info("Version call: " + version);
  }
}
