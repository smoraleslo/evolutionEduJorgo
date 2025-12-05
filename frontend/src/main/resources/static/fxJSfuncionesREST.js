function fxJSeliminarInstitucion(tipo, elemento) {
    const rbd = elemento.dataset.rbd;
    swal({
        title: "¿Está seguro de que desea eliminar los datos seleccionados?",
        text: "Una vez eliminados, no podrán ser restaurados",
        icon: "warning",
        buttons: true,
        dangerMode: true,
    })
    .then((OK) => {
        if (OK) {
            $.ajax({
                url: `/${tipo}/eliminar/REST/${rbd}`,
                success:function (res) {
                    console.log(res);
                },
            });
            swal(`${tipo.charAt(0).toUpperCase() + tipo.slice(1)} eliminado exitosamente`, {
                icon: "success",
            }).then((ok) => {
                if (ok) {
                    location.href = `/${tipo}/listar/REST`;
                }
            });
        } else {
            swal("Los datos no han sufrido cambios");
        }
    });
}


function fxJSeliminarElemento(tipo, id) {
    swal({
        title: "¿Está seguro de que desea eliminar los datos seleccionados?",
        text: "Una vez eliminados, no podrán ser restaurados",
        icon: "warning",
        buttons: true,
        dangerMode: true,
    })
    .then((OK) => {
        if (OK) {
            $.ajax({
                url: `/${tipo}/eliminar/REST/${id}`,
                success: function(res) {
                    swal(`${tipo.charAt(0).toUpperCase() + tipo.slice(1)} eliminado exitosamente`, {
                        icon: "success",
                    }).then(() => {
                        location.href = `/${tipo}/listar/REST`; // Redirige solo al terminar
                    });
                },
                error: function(err) {
                    swal("Ocurrió un error al eliminar el registro.", {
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
