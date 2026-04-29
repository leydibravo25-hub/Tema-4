using System;
using System.Collections.Generic;
using System.Text;

namespace CincoPolimorfismo
{
    public class Animal
    {
        public virtual string HacerSonido()
        {
            return "El animal hace un sonido";
        }
    }
}
