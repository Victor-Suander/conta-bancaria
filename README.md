## Desafio: Criar uma classe `ContaBancaria` que proteja o saldo do cliente.

## Regras de Negócio

*   **Atributos Privados:** Os atributos `titular`, `saldo` e `limite` devem ser `private`.
*   **Acesso ao Saldo:** O saldo não pode ser alterado diretamente e não deve existir `setSaldo()`. A consulta deve ser feita exclusivamente através de `getSaldo()`.
*   **Saldo Inicial:** O valor inicial do saldo deve ser `0`.
*   **Depósitos:** O método `depositar(double valor)` deve aceitar apenas valores maiores que `0`.
*   **Saques:** O método `sacar(double valor)` deve verificar se existe saldo suficiente e não pode permitir que o saldo fique negativo.
*   **Uso do Limite:** O limite deve representar um valor adicional que pode ser utilizado caso o saldo não seja suficiente.
