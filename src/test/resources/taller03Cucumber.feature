Feature: Creación de alarmas recurrentes

  @Regression
  Scenario Outline: Crear alarma recurrente para el taller de Automatización Móvil

    Given el usuario abre la aplicacion Reloj
    When el usuario crea una alarma a las "<hora>" "<minutos>" "<periodo>"
    And configura la repeticion para los dias "<dias>"
    And nombra la etiqueta "<titulo>"
    And guarda la alarma
    Then la alarma aparece en la lista de alarmas

    Examples:
      | hora | minutos | periodo | titulo               | dias             |
      | 7    | 05      | pm      | Automatización Móvil | Lunes, Miércoles |
