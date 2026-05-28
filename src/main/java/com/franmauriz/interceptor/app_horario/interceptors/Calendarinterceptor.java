package com.franmauriz.interceptor.app_horario.interceptors;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

@Component("calendarinterceptor")
public class Calendarinterceptor implements HandlerInterceptor{

    @Value("${config.calendar.open}")
    private Integer open;
    
    @Value("${config.calendar.close}")
    private Integer close;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        if((hour >= open) && (hour <= close)){
            StringBuilder message = new StringBuilder("Bienvenidos al hrario de atención al cliente");
            message.append(", atendemos desde las ");
            message.append(open);
            message.append(" hora hasta las ");
            message.append(close);
            message.append(" hora.");
            request.setAttribute("message", message.toString());
            return true;
        }else{

            ObjectMapper mapper =new ObjectMapper();
            Map<String,Object> data = new HashMap<>();
            StringBuilder message = new StringBuilder("Cerrdo, fuera de horario de atención.");
            message.append(" Atendemos desde las ");
            message.append(open);
            message.append(" horas hasta las ");
            message.append(close);
            message.append(" horas.");
            data.put("message",message.toString());
            data.put("date",new Date());
            response.setContentType("application/json");
            response.setStatus(401);
            response.getWriter().write(mapper.writeValueAsString(data));
            return false;
        }
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {
        
    }
    
}
