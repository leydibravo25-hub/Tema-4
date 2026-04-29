using System;
using System.Collections.Generic;
using System.Text;

namespace CincoPolimorfismo
{
    public class Vehiculo
    {
        public virtual string MostrarVelocidad()
        {
            return "Velocidad desconocida";
        }
    }
}
