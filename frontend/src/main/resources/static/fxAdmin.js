function fxJAprobarInstitucion(elemento) {
    const rbd = elemento.dataset.rbd;
    swal({
        title: "¿Está seguro de que desea aprobar la institucion seleccionada?",
        icon: "warning",
        buttons: true,
        dangerMode: true,
    })
    .then((OK) => {
        if (OK) {
            $.ajax({
                url: `/evoedu/aprobarInstitucion/${rbd}`,
                success:function (res) {
                    swal(`Aprobado exitosamente`, {
                        icon: "success",
                    }).then(() => {
                        location.href = `/evoedu/adminPanel`; // Redirige solo al terminar
                    });
                },
                error: function(err) {
                    swal("Ocurrió un error al aprobar la institucion .", {
                        icon: "error",
                    });
                    console.error(err);
                }
            });
        } else {
            swal("Los datos no han sufrido cambios");
        }
    });
}
            

function fxJRechazarInstitucion(elemento) {
    const rbd = elemento.dataset.rbd;
    swal({
        title: "¿Está seguro de que desea rechazar la institucion seleccionada?",
        icon: "warning",
        buttons: true,
        dangerMode: true,
    })
    .then((OK) => {
        if (OK) {
            $.ajax({
                url: `/evoedu/institucion/rechazar/${rbd}`,
                success:function (res) {
                    console.log(res);
                },
            });
            swal(`Institucion Rechazada exitosamente`, {
                icon: "success",
            }).then((ok) => {
                if (ok) {
                    location.href = `/evoedu/admin/verificar`;
                }
            });
        } else {
            swal("Los datos no han sufrido cambios");
        }
    });
}