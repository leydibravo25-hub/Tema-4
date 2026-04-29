using System;
using System.Collections.Generic;
using System.Text;

namespace CincoPolimorfismo
{
    public class Estudiante
    {
        public virtual double CalcularPromedio(double n1, double n2)
        {
            return (n1 + n2) / 2;
        }
    }
}
