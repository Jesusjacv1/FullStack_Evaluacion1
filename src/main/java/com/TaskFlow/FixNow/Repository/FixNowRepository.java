package com.TaskFlow.FixNow.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.TaskFlow.FixNow.Model.Estado;
import com.TaskFlow.FixNow.Model.FixNowModel;
import com.TaskFlow.FixNow.Model.Prioridad;
@Repository
public class FixNowRepository { 


    private List<FixNowModel> listas = new ArrayList<>();

    public FixNowRepository (){
        listas.add(new FixNowModel(1,"Mantencion","Disco Duro Roto",Estado.EN_PROGRESO,Prioridad.MEDIA, "01-02-2021", "02-03-2021"));

    }

}
