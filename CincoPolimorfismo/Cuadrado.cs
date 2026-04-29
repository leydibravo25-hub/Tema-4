using System;
using System.Collections.Generic;
using System.Text;

namespace CincoPolimorfismo
{
    public class Cuadrado : Figura
    {
        public override double CalcularArea(double lado)
        {
            return lado * lado;
        }
    }
}
