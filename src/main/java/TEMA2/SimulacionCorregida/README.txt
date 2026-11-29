SIMULACRO VETERINARIA - VERSION CORREGIDA

Estructura:
- Controller: GestionaVeterinario
- Service: IServicioMascotas y ServicioMascotas
- Repository: IRepositorioMascotas y RepositorioMascotas
- Models: Mascota, Propietario y EspecieMascota
- Exception: VeterinariaException
- Utiles: UtilesDomXML

Ejecución:
Desde la carpeta del proyecto, compila los .java y ejecuta:
TEMA2.Simulacion.Controller.GestionaVeterinario

El XML de ejemplo está en src/main/resources/veterinaria.xml.
Se presupone esta estructura porque el XML original no venía incluido en el ZIP recibido:
<clinica>
  <mascota id="1" especie="PERRO">
    <nombre>Rocky</nombre>
    <propietario><nombre>María</nombre></propietario>
  </mascota>
</clinica>

La mascota de id 3 tiene nombre vacío para demostrar que findAll registra el error
 y continúa leyendo el siguiente registro. El controlador prueba una inserción y un ID duplicado.
Los errores técnicos se registran mediante java.util.logging y no se convierten en
VeterinariaException. El controlador no recibe excepciones.

NOTA: En un entorno real conviene que el repositorio comunique el resultado de escritura
para distinguir un guardado correcto de un fallo técnico. Aquí se mantiene el contrato
simple solicitado en el ejercicio (findAll y save sin propagar excepciones al controlador).
