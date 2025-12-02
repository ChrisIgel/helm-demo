package org.acme;

import com.marcnuri.helm.Helm;

public class Main {
  public static void main(String[] args) {
    System.out.println("Helm version: " + Helm.version().call());
  }
}
