using System;
using System.Collections.Generic;
using System.Text;

namespace CincoPolimorfismo
{
    public class EmpleadoTiempoCompleto : Empleado
    {
        public override double CalcularSalario()
        {
            return 5000;
        }
    }
}
