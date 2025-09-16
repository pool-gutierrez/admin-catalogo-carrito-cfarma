package com.boticascfarma.controller;

import java.io.IOException;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.servlet.annotation.MultipartConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.boticascfarma.entity.Producto;
import com.boticascfarma.entity.ProductoStock;
import com.boticascfarma.entity.Sede;
import com.boticascfarma.service.CloudinaryService;
import com.boticascfarma.service.MarcaService;
import com.boticascfarma.service.ProductoService;
import com.boticascfarma.service.ProductoStockService;
import com.boticascfarma.service.SedeService;
import com.boticascfarma.service.SintomaService;
import com.boticascfarma.service.SubcategoriaService;

@Controller
@MultipartConfig
@RequestMapping(value = "/producto")
public class ProductoController {

	@Autowired
	private ProductoService productoService;
	@Autowired
	private SubcategoriaService subcategoriaService;
	@Autowired
	private MarcaService marcaService;
	@Autowired
	private SintomaService sintomaService;
	@Autowired
	private CloudinaryService cloudinaryService;
	@Autowired
	private ProductoStockService productoStockService;
	@Autowired
	private SedeService sedeService;

	@RequestMapping(value = {"","/"}, method = RequestMethod.GET)
	public String listarProducto(Model model) {
		Collection<Producto> productos = productoService.findAll();
		model.addAttribute("productos", productos);
		return "producto_list";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.GET)
	public String registrarproductosGet(Model model) {
		model.addAttribute("producto", new Producto());
		model.addAttribute("subcategorias", subcategoriaService.findAllActive());
		model.addAttribute("marcas", marcaService.findAllActive());
		model.addAttribute("sintomas", sintomaService.findAllActive());
		return "producto_save";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST, consumes = "multipart/form-data")
	public String registrarProductoPost(@ModelAttribute Producto producto, @RequestParam("img") MultipartFile imagen, 
			Model model)
			throws IOException {
		if (productoService.findByNombre(producto.getNombre().trim()) != null) {
			model.addAttribute("producto", producto);
			model.addAttribute("subcategorias", subcategoriaService.findAllActive());
			model.addAttribute("marcas", marcaService.findAllActive());
			model.addAttribute("sintomas", sintomaService.findAllActive());
			model.addAttribute("error", "error");
			return "producto_save";
		}
		Map<?, ?> result = cloudinaryService.upload(imagen);
		producto.setImagen(result.get("secure_url").toString());
		producto.setImagenId(result.get("public_id").toString());
		producto.setEstado(true);
		producto.setNombre(producto.getNombre().trim());
		productoService.insert(producto);
		Collection<Sede> sedes = sedeService.findAll();
		for(Sede sede :  sedes) {
			ProductoStock productoStock = new ProductoStock();
			productoStock.setProducto(producto);
			productoStock.setSede(sede);
			productoStock.setStock(0);
			productoStockService.insert(productoStock);
		}
		return "redirect:/producto/";
	}

	@RequestMapping(value = "/actualizar/{productoId}", method = RequestMethod.GET)
	public String actualizarProductoGet(@PathVariable Integer productoId, Model model) {
		Producto producto = productoService.findById(productoId);
		if (producto == null) {
			return "redirect:/producto/";
		}
		model.addAttribute("producto", producto);
		model.addAttribute("subcategorias", subcategoriaService.findAll());
		model.addAttribute("marcas", marcaService.findAll());
		model.addAttribute("sintomas", sintomaService.findAll());
		return "producto_update";
	}

	@RequestMapping(value = "/actualizar/{productoId}", method = RequestMethod.POST)
	public String actualizarProductoPost(@PathVariable Integer productoId, Producto producto,
			@RequestParam("img") MultipartFile imagen) throws IOException {
		Producto productoDb = productoService.findById(productoId);
		if (!productoDb.getNombre().equals(producto.getNombre().trim()) 
				&& productoService.findByNombre(producto.getNombre().trim()) != null) {
			return "redirect:/producto/actualizar/" + productoId + "?error";
		}
		if (imagen.getBytes().length == 0) {
			producto.setImagen(productoDb.getImagen());
			producto.setImagenId(productoDb.getImagenId());
			producto.setEstado(productoDb.getEstado());
			producto.setNombre(producto.getNombre().trim());
			productoService.update(producto);
			return "redirect:/producto/";
		}

		cloudinaryService.delete(productoService.findById(productoId).getImagenId());
		Map<?, ?> result = cloudinaryService.upload(imagen);
		producto.setImagen(result.get("secure_url").toString());
		producto.setImagenId(result.get("public_id").toString());
		producto.setEstado(productoDb.getEstado());
		producto.setNombre(producto.getNombre().trim());
		productoService.update(producto);
		return "redirect:/producto/";
	}

	@RequestMapping(value = "/desactivar/{productoId}", method = RequestMethod.GET)
	public String desactivarProducto(@PathVariable Integer productoId) {
		Producto producto = productoService.findById(productoId);
		producto.setEstado(false);
		productoService.update(producto);
		return "redirect:/producto/";
	}

	@RequestMapping(value = "/activar/{productoId}", method = RequestMethod.GET)
	public String activarProducto(@PathVariable Integer productoId) {
		Producto producto = productoService.findById(productoId);
		producto.setEstado(true);
		productoService.update(producto);
		return "redirect:/producto/";
	}
	
	/*------------------------------------------------------------------------------------------------------*/
	
	@RequestMapping(value = "/stock/{productoId}", method = RequestMethod.GET)
	public String listarProductoStock(@PathVariable Integer productoId, Model model) {
		Producto producto = productoService.findById(productoId);
		if (producto == null) {
			return "redirect:/producto/";
		}
		Collection<ProductoStock> stockProductos = productoStockService.findByProducto(producto);
		model.addAttribute("stocks", stockProductos);
		model.addAttribute("producto", producto);
		return "producto_stock_list";
	}

	@RequestMapping(value = "/actualizar-stock", method = RequestMethod.POST)
	public String registrarStockPost(@RequestParam("productoStockId") Integer productoStockId, 
			@RequestParam("stockUpdate") Integer stockUpdate) {
		ProductoStock productoStock = productoStockService.findById(productoStockId);
		if (productoStock == null) {
			return "redirect:/producto/";
		}
		productoStock.setStock(stockUpdate);
		productoStockService.update(productoStock);
		return "redirect:/producto/stock/"+productoStock.getProducto().getProductoId();
	}
	
	@RequestMapping(value = "/actualizar-stock-general", method = RequestMethod.POST)
	public String registrarStockGeneralPost(@RequestParam("productoId") Integer productoId, 
			@RequestParam("stockUpdate") Integer stockUpdate) {
		Producto producto = productoService.findById(productoId);
		if (producto == null) {
			return "redirect:/producto/";
		}
		productoStockService.updateByProducto(producto, stockUpdate);
		return "redirect:/producto/stock/"+productoId;
	}
	
	@RequestMapping(value = "/actualizar-stock-masivo", method = RequestMethod.POST)
	public String registrarStockMasivoPost(@RequestParam("productoId") Integer[] productoId, 
			@RequestParam("stockUpdate") Integer stockUpdate) {
		if (stockUpdate == null || productoId.length == 0) {
			return "redirect:/producto/";
		}
		Set<Producto> productos = new HashSet<>();
		for (Integer proId : productoId) {
			productos.add(new Producto(proId));
		}
		for (Producto producto : productos) {
			productoStockService.updateByProducto(producto, stockUpdate);
		}
		return "redirect:/producto/";
	}
}
