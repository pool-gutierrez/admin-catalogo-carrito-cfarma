package com.boticascfarma.controller;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.boticascfarma.entity.Empleado;
import com.boticascfarma.service.EmpleadoService;

@Controller
public class HomeController {

	@Autowired
	private EmpleadoService empleadoService;
	@Autowired
	private BCryptPasswordEncoder bCrypt;

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String main() {
		return "redirect:/cuenta";
	}
	
	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public String login(Authentication authentication) {
		if (authentication != null) {
			return "redirect:/";
		}
		return "login";
	}

	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String cerrarSesion(HttpServletRequest request, HttpServletResponse response, 
			@RequestParam(name = "redirect", required = false) String redirect) {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication != null) {
			new SecurityContextLogoutHandler().logout(request, response, authentication);
		}
		Cookie jsessionId = new Cookie("JSESSIONID", "");
		Cookie rememberMeCookie = new Cookie("remember-me", "");
		rememberMeCookie.setMaxAge(0);
		jsessionId.setMaxAge(0);
		response.addCookie(rememberMeCookie);
		response.addCookie(jsessionId);
		if (redirect == null) {
			return "redirect:login?logout";
		} else {
			return "redirect:login?logout&redirect";
		}
	}

	@RequestMapping(value = "/cuenta", method = RequestMethod.GET)
	public String visualizarCuenta(Model model, Authentication authentication) {
		model.addAttribute("empleado", empleadoService.findByUsuario(authentication.getName()));
		return "cuenta_view";
	}

	@RequestMapping(value = "/cuenta/", method = RequestMethod.GET)
	public String actualizarCuenta(Model model, Authentication authentication) {
		Empleado empleado = empleadoService.findByUsuario(authentication.getName());
		empleado.setContrasena("");
		model.addAttribute("empleado", empleado);
		return "cuenta_update";
	}

	@RequestMapping(value = "/cuenta/", method = RequestMethod.POST)
	public String actualizarCuentaPost(Model model, Empleado empleado, Authentication authentication,
			@RequestParam(name = "chkUpdatePassword", required = false) String chkContrasenaNueva,
			@RequestParam(name = "newPassword", required = false) String contrasenaNueva,
			@RequestParam(name = "newPasswordConfirm", required = false) String contrasenaNuevaConfirmacion) {
		Empleado empleadoDb = empleadoService.findByUsuario(authentication.getName());
		if (!empleadoDb.getUsuario().equals(empleado.getUsuario().trim())  
				&& empleadoService.findByUsuario(empleado.getUsuario()) != null) {
			empleado.setContrasena("");
			model.addAttribute("mensaje","El nombre de usuario ya existe, inténtelo de nuevo.");
			model.addAttribute("empleado", empleadoDb);
			return "cuenta_update";
		}
		if (chkContrasenaNueva != null) {
			if ((contrasenaNueva.equals(contrasenaNuevaConfirmacion))
					&& bCrypt.matches(empleado.getContrasena(), empleadoDb.getContrasena())) {
				empleadoDb.setCelular(empleado.getCelular());
				empleadoDb.setCorreo(empleado.getCorreo());
				empleadoDb.setDireccion(empleado.getDireccion());
				empleadoDb.setUsuario(empleado.getUsuario());
				empleadoDb.setContrasena(bCrypt.encode(contrasenaNuevaConfirmacion));
				empleadoService.update(empleadoDb);
				return "redirect:/logout?redirect";
			} else if (!bCrypt.matches(empleado.getContrasena(), empleadoDb.getContrasena())) {
				empleado.setContrasena("");
				model.addAttribute("mensaje",
						"Para realizar los cambios, debe ingresar su contraseña actual correctamente.");
				model.addAttribute("empleado", empleado);
				return "cuenta_update";
			} else {
				model.addAttribute("mensaje", "Las contraseñas no coinciden.");
				model.addAttribute("empleado", empleado);
				return "cuenta_update";
			}
		} else {
			if (bCrypt.matches(empleado.getContrasena(), empleadoDb.getContrasena())) {
				empleadoDb.setCelular(empleado.getCelular());
				empleadoDb.setCorreo(empleado.getCorreo());
				empleadoDb.setDireccion(empleado.getDireccion());
				if (!empleadoDb.getUsuario().equals(empleado.getUsuario())) {
					empleadoDb.setUsuario(empleado.getUsuario());
					empleadoDb.setContrasena(empleadoDb.getContrasena());
					empleadoService.update(empleadoDb);
					return "redirect:/logout?redirect";
				} else {
					empleadoDb.setUsuario(empleado.getUsuario());
					empleadoDb.setContrasena(empleadoDb.getContrasena());
					empleadoService.update(empleadoDb);
					return "redirect:/";
				}
			} else {
				empleado.setContrasena("");
				model.addAttribute("mensaje",
						"Para realizar los cambios, debe ingresar su contraseña actual correctamente.");
				model.addAttribute("empleado", empleado);
				return "cuenta_update";
			}
		}
	}
}
