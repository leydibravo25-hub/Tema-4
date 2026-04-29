namespace CincoPolimorfismo
{
    public partial class Form1 : Form
    {
        public Form1()
        {
            InitializeComponent();
        }

        private void btnAgregar_Click(object sender, EventArgs e)
        {
            Animal miAnimal = new Perro(); // Polimorfismo

            string nombre = txtNombre.Text;
            string sonido = miAnimal.HacerSonido();

            listView1.Items.Add(nombre + " -> " + sonido);
        }
    }
    }

