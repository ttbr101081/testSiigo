Feature: E2E


  @E2E
  Scenario Outline: CrearCleinte
    Given Login <url> <user> <password>
    When hacer clic en el botón crear
    And Completar los datos basicos <nombre> <apellido>  <ciudad> <direccion>
    And Completar los datos de facturacion <user> <telefono> <codigopostal> <indicativo>
    And completar los datos de contacto <nombre> <apellido> <user>
    Then Finalizar la creacion de cliente tercero hasta la visualizacion <texto>
    Examples:
      | url                                   | user                              | password                   | texto                | nombre    | apellido | codigopostal |   telefono | indicativo | ciudad | direccion |

      | "https://qastaging.siigo.com/#/login" | "retoautomationsiigo@yopmail.com" | "T4b4ck0ff1c3P455w0rd658*" | "Perfil del tercero" | "Rodrigo" | "Teran"  | "170252"     |"0891080200"|  "593"     | "a"    |  "Quito"  |