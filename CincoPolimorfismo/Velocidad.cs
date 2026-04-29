using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Text;
using System.Windows.Forms;

namespace CincoPolimorfismo
{
    public partial class Velocidad : Form
    {
        public Velocidad()
        {
            InitializeComponent();
        }

        private void btnVelocidad_Click(object sender, EventArgs e)
        {
            Vehiculo v = new Auto();

            string modelo = txtModelo.Text;
            string velocidad = v.MostrarVelocidad();

            listView1.Items.Add(modelo + " - " + velocidad);
        }
    }
}
