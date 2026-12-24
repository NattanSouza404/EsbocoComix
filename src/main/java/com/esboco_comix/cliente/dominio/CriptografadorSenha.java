package com.esboco_comix.cliente.dominio;

public interface CriptografadorSenha {
    String hashSenha(Senha senha, String salt);
    String generateSalt();
}
