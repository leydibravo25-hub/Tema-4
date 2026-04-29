using System;
using System.Collections.Generic;
using System.Text;

namespace CincoPolimorfismo
{
    public class Auto : Vehiculo
    {
        public virtual string MostrarVelocidad()
        {
            return "Velocidad desconocida";
        }
    }
}
