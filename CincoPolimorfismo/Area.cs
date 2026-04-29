using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace CincoPolimorfismo
{
    public partial class Area : Form
    {
        public Area()
        {
            InitializeComponent();
        }

        private void btnCalcular_Click(object sender, EventArgs e)
        {
            Figura fig = new Cuadrado();

            double lado = Convert.ToDouble(txtLado.Text);
            double area = fig.CalcularArea(lado);

            listView1.Items.Add("Área: " + area);
        }
    }
}
