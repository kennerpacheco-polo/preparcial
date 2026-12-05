
package com.papeleria.preexamen.bd;

import com.papeleria.preexamen.entidades.Cliente;
import com.papeleria.preexamen.entidades.Inventario;
import com.papeleria.preexamen.entidades.Producto;
import com.papeleria.preexamen.entidades.Proveedor;
import com.papeleria.preexamen.entidades.TipoDocumento;
import com.papeleria.preexamen.entidades.Vendedor;
import com.papeleria.preexamen.entidades.Venta;
import java.util.ArrayList;

/**
 *
 * @author Yesid
 */
public class DataBase {
   public static ArrayList<TipoDocumento> listaTiposDocumento = new ArrayList<>();
   public static ArrayList<Cliente> listaClientes = new ArrayList<>();
   public static ArrayList<Proveedor> listaProveedores = new ArrayList<>();
   public static ArrayList<Producto> listaProductos = new ArrayList<>();
   public static ArrayList<Vendedor> listaVendedores = new ArrayList<>();
   public static ArrayList<Inventario> listaInventario = new ArrayList<>();
   public static ArrayList<Venta> listaVentas = new ArrayList<>();
}
