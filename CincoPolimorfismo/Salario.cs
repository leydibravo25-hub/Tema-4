using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace CincoPolimorfismo
{
    public partial class Salario : Form
    {
        public Salario()
        {
            InitializeComponent();
        }

        private void btnCalcular_Click(object sender, EventArgs e)
        {
            Empleado emp = new EmpleadoTiempoCompleto();

            string nombre = txtNombre.Text;
            double salario = emp.CalcularSalario();

            listView1.Items.Add(nombre + " - $" + salario);
        }
    }
}
