namespace CincoPolimorfismo
{
    partial class Menu
    {
        /// <summary>
        /// Required designer variable.
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// Clean up any resources being used.
        /// </summary>
        /// <param name="disposing">true if managed resources should be disposed; otherwise, false.</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows Form Designer generated code

        /// <summary>
        /// Required method for Designer support - do not modify
        /// the contents of this method with the code editor.
        /// </summary>
        private void InitializeComponent()
        {
            btnAnimal = new Button();
            btnEmpleadosalario = new Button();
            btnAreadefigura = new Button();
            btnVelocidaddevehiculos = new Button();
            btnPromedioestudiante = new Button();
            label1 = new Label();
            SuspendLayout();
            // 
            // btnAnimal
            // 
            btnAnimal.Location = new Point(135, 79);
            btnAnimal.Name = "btnAnimal";
            btnAnimal.Size = new Size(75, 23);
            btnAnimal.TabIndex = 0;
            btnAnimal.Text = "Animal";
            btnAnimal.UseVisualStyleBackColor = true;
            btnAnimal.Click += btnAnimal_Click;
            // 
            // btnEmpleadosalario
            // 
            btnEmpleadosalario.Location = new Point(311, 85);
            btnEmpleadosalario.Name = "btnEmpleadosalario";
            btnEmpleadosalario.Size = new Size(109, 23);
            btnEmpleadosalario.TabIndex = 1;
            btnEmpleadosalario.Text = "Empleado Salario";
            btnEmpleadosalario.UseVisualStyleBackColor = true;
            btnEmpleadosalario.Click += btnEmpleadosalario_Click;
            // 
            // btnAreadefigura
            // 
            btnAreadefigura.Location = new Point(526, 88);
            btnAreadefigura.Name = "btnAreadefigura";
            btnAreadefigura.Size = new Size(103, 23);
            btnAreadefigura.TabIndex = 2;
            btnAreadefigura.Text = "Area de Figura";
            btnAreadefigura.UseVisualStyleBackColor = true;
            btnAreadefigura.Click += btnAreadefigura_Click;
            // 
            // btnVelocidaddevehiculos
            // 
            btnVelocidaddevehiculos.Location = new Point(160, 171);
            btnVelocidaddevehiculos.Name = "btnVelocidaddevehiculos";
            btnVelocidaddevehiculos.Size = new Size(137, 23);
            btnVelocidaddevehiculos.TabIndex = 3;
            btnVelocidaddevehiculos.Text = "Velocidad de Vehiculos";
            btnVelocidaddevehiculos.UseVisualStyleBackColor = true;
            btnVelocidaddevehiculos.Click += btnVelocidaddevehiculos_Click;
            // 
            // btnPromedioestudiante
            // 
            btnPromedioestudiante.Location = new Point(450, 175);
            btnPromedioestudiante.Name = "btnPromedioestudiante";
            btnPromedioestudiante.Size = new Size(134, 23);
            btnPromedioestudiante.TabIndex = 4;
            btnPromedioestudiante.Text = "Promedio Estudiante";
            btnPromedioestudiante.UseVisualStyleBackColor = true;
            btnPromedioestudiante.Click += btnPromedioestudiante_Click;
            // 
            // label1
            // 
            label1.AutoSize = true;
            label1.Location = new Point(341, 28);
            label1.Name = "label1";
            label1.Size = new Size(94, 15);
            label1.TabIndex = 5;
            label1.Text = "POLIMORFISMO";
            // 
            // Menu
            // 
            AutoScaleDimensions = new SizeF(7F, 15F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(label1);
            Controls.Add(btnPromedioestudiante);
            Controls.Add(btnVelocidaddevehiculos);
            Controls.Add(btnAreadefigura);
            Controls.Add(btnEmpleadosalario);
            Controls.Add(btnAnimal);
            Name = "Menu";
            Text = "Menu";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private Button btnAnimal;
        private Button btnEmpleadosalario;
        private Button btnAreadefigura;
        private Button btnVelocidaddevehiculos;
        private Button btnPromedioestudiante;
        private Label label1;
    }
}