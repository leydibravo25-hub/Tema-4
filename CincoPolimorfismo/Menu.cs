using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;
using static System.Windows.Forms.DataFormats;

namespace CincoPolimorfismo
{
    public partial class Menu : Form
    {
        public Menu()
        {
            InitializeComponent();
        }

        private void btnAnimal_Click(object sender, EventArgs e)
        {
            Form1 form1 = new Form1();
            form1.ShowDialog();
        }

        private void btnEmpleadosalario_Click(object sender, EventArgs e)
        {
            Salario salario = new Salario();
            salario.ShowDialog();
        }

        private void btnAreadefigura_Click(object sender, EventArgs e)
        {
            Area area = new Area();
            area.ShowDialog();
        }

        private void btnVelocidaddevehiculos_Click(object sender, EventArgs e)
        {
            Velocidad velocidad = new Velocidad();
            velocidad.ShowDialog();
        }

        private void btnPromedioestudiante_Click(object sender, EventArgs e)
        {
            Promedio promedio = new Promedio();
            promedio.ShowDialog();
        }
    }
}
