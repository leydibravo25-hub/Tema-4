namespace CincoPolimorfismo
{
    partial class Velocidad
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
            label1 = new Label();
            txtModelo = new TextBox();
            listView1 = new ListView();
            btnVelocidad = new Button();
            SuspendLayout();
            // 
            // label1
            // 
            label1.AutoSize = true;
            label1.Location = new Point(90, 87);
            label1.Name = "label1";
            label1.Size = new Size(48, 15);
            label1.TabIndex = 0;
            label1.Text = "Modelo";
            // 
            // txtModelo
            // 
            txtModelo.Location = new Point(178, 87);
            txtModelo.Name = "txtModelo";
            txtModelo.Size = new Size(100, 23);
            txtModelo.TabIndex = 1;
            // 
            // listView1
            // 
            listView1.Location = new Point(416, 98);
            listView1.Name = "listView1";
            listView1.Size = new Size(121, 97);
            listView1.TabIndex = 2;
            listView1.UseCompatibleStateImageBehavior = false;
            // 
            // btnVelocidad
            // 
            btnVelocidad.Location = new Point(236, 192);
            btnVelocidad.Name = "btnVelocidad";
            btnVelocidad.Size = new Size(75, 23);
            btnVelocidad.TabIndex = 3;
            btnVelocidad.Text = "Velocidad";
            btnVelocidad.UseVisualStyleBackColor = true;
            btnVelocidad.Click += btnVelocidad_Click;
            // 
            // Velocidad
            // 
            AutoScaleDimensions = new SizeF(7F, 15F);
            AutoScaleMode = AutoScaleMode.Font;
            ClientSize = new Size(800, 450);
            Controls.Add(btnVelocidad);
            Controls.Add(listView1);
            Controls.Add(txtModelo);
            Controls.Add(label1);
            Name = "Velocidad";
            Text = "Velocidad";
            ResumeLayout(false);
            PerformLayout();
        }

        #endregion

        private Label label1;
        private TextBox txtModelo;
        private ListView listView1;
        private Button btnVelocidad;
    }
}