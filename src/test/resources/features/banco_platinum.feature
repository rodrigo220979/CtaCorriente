Feature: Gestión de login y hora médica veterinaria en Banco Platinum

  Background:
    Given que el ejecutivo abre el navegador en la página de inicio de Banco Platinum

  Scenario: Login exitoso con credenciales válidas
    When ingresa el usuario "ejecutivo" y la contraseña "ejecuti"
    And presiona el botón de login
    Then el sistema debe mostrar la página de inicio del ejecutivo

  Scenario: Login fallido con credenciales erróneas
    When ingresa el usuario "usuario_invalido" y la contraseña "clave_invalida"
    And presiona el botón de login
    Then el sistema debe mostrar un mensaje de error de credenciales

  Scenario: Registro de hora médica veterinaria
    When navega a la página de registro de hora médica veterinaria
    And completa el formulario con rut "11.111.111-1", mascota "Firulais", fecha "2025-12-31" y hora "10:30"
    And confirma el registro de la hora
    Then el sistema debe indicar que la hora médica veterinaria fue registrada correctamente
