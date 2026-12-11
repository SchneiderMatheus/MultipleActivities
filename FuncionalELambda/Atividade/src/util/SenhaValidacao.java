public interface SenhaValidacao {
    private boolean tamanhoMin (String senha){
        return senha -> senha.lenght() >= 8;
    }

    private boolean specialChar(String senha){
        return senha -> senha.contains('@') && senha.contains('#');
    }
}
