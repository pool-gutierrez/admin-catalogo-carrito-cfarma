<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<div class="col-xl-8 col-lg-7">
	<div class="card shadow mb-4">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fa fa-bar-chart"></i> Ventas por distrito ingresos
				<i class="fa fa-desktop"></i>
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseDis" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseDis">
			<div class="card-body">
				<div class="chart-area">
					<canvas id="chartIngresosDistrito"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
    var delayed;
    var ctx = document.getElementById("chartIngresosDistrito");
    var myLineChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ${distritoIngresosNombre},
            datasets: [{
                    label: "Ingreso obtenido (S/)",
                    backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                    borderColor: "#FF9C00",
                    data: ${distritoIngresosIngresos}
                }]
        },
        options: {
            responsive: true,
            animation: {
                onComplete: () => {
                    delayed = true;
                },
                delay: (context) => {
                    let delay = 0;
                    if (context.type === 'data' && context.mode === 'default' && !delayed) {
                        delay = context.dataIndex * 500 + context.datasetIndex * 100;
                    }
                    return delay;
                }
            },
            scales: {
                x: {
                    stacked: true
                },
                y: {
                    stacked: true
                }
            },
            elements: {
                bar: {
                    borderWidth: 2
                }
            },
            plugins: {
                legend: {
                    position: 'top'
                }
            }
        }
    });
</script>

<div class="col-xl-4 col-lg-5">
	<div class="card shadow mb-4">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fa fa-pie-chart"></i> Ventas por distrito porcentaje
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseDis" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseDis">
			<div class="card-body">
				<div class="chart-pie pt-4 pb-2">
					<canvas id="chartPorcentajeDistrito"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
    var delayed;
    var ctx = document.getElementById("chartPorcentajeDistrito");
    var myLineChart = new Chart(ctx, {
        type: 'pie',
        data: {
            labels: ${distritoIngresosNombre},
            datasets: [{
                    label: "Porcentaje de venta (%)",
                    backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                    borderColor: "#FF9C00",
                    hoverOffset: 4,
                    data: ${distritoIngresosPorcentaje}
                }]
        },
        options: {
            responsive: true,
            animation: {
                onComplete: () => {
                    delayed = true;
                },
                delay: (context) => {
                    let delay = 0;
                    if (context.type === 'data' && context.mode === 'default' && !delayed) {
                        delay = context.dataIndex * 500 + context.datasetIndex * 100;
                    }
                    return delay;
                }
            },
            plugins: {
                legend: {
                    position: 'top'
                }
            }
        }
    });
</script>

<div class="col-xl-8 col-lg-7">
	<div class="card shadow mb-4">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fa fa-pie-chart"></i> Ventas por sede ingresos
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseSed" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseSed">
			<div class="card-body">
				<div class="chart-pie">
					<canvas id="chartIngresosSede"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
    var delayed;
    var ctx = document.getElementById("chartIngresosSede");
    var myLineChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ${sedeIngresosNombre},
            datasets: [{
                    label: "Ingreso obtenido (S/)",
                    backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                    borderColor: "#FF9C00",
                    data: ${sedeIngresosIngresos}
                }]
        },
        options: {
            responsive: true,
            animation: {
                onComplete: () => {
                    delayed = true;
                },
                delay: (context) => {
                    let delay = 0;
                    if (context.type === 'data' && context.mode === 'default' && !delayed) {
                        delay = context.dataIndex * 500 + context.datasetIndex * 100;
                    }
                    return delay;
                }
            },
            scales: {
                x: {
                    stacked: true
                },
                y: {
                    stacked: true
                }
            },
            elements: {
                bar: {
                    borderWidth: 2
                }
            },
            plugins: {
                legend: {
                    position: 'top'
                }
            }
        }
    });
</script>

<div class="col-xl-4 col-lg-5">
	<div class="card shadow mb-4">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fa fa-pie-chart"></i> Ventas por sede porcentaje
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseSed" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseSed">
			<div class="card-body">
				<div class="chart-pie pt-4 pb-2">
					<canvas id="chartPorcentajeSede"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
    var delayed;
    var ctx = document.getElementById("chartPorcentajeSede");
    var myLineChart = new Chart(ctx, {
        type: 'pie',
        data: {
            labels: ${sedeIngresosNombre},
            datasets: [{
                    label: "Porcentaje de venta (%)",
                    backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                    borderColor: "#FF9C00",
                    hoverOffset: 4,
                    data: ${sedeIngresosPorcentaje}
                }]
        },
        options: {
            responsive: true,
            animation: {
                onComplete: () => {
                    delayed = true;
                },
                delay: (context) => {
                    let delay = 0;
                    if (context.type === 'data' && context.mode === 'default' && !delayed) {
                        delay = context.dataIndex * 500 + context.datasetIndex * 100;
                    }
                    return delay;
                }
            },
            plugins: {
                legend: {
                    position: 'top'
                }
            }
        }
    });
</script>