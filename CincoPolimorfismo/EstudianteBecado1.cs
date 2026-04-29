using System;
using System.Collections.Generic;
using System.Text;

namespace CincoPolimorfismo
{
    public class EstudianteBecado1 : Estudiante
    {
        public override double CalcularPromedio(double n1, double n2)
        {
            return ((n1 + n2) / 2) + 1; // bono
        }
    }
}
