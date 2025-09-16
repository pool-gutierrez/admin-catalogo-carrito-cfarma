<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<div class="col-xl-8 col-lg-7">
	<div class="card shadow mb-4 rounded">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fas fa-chart-line"></i> Top 5 ventas por empleados ingresos
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseEmp" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseEmp">
			<div class="card-body">
				<div class="chart-area">
					<canvas id="chartIngresosEmpleado"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
    var delayed;
    var ctx = document.getElementById("chartIngresosEmpleado");
    var myLineChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ${empleadoIngresosNombre},
            datasets: [{
                    label: "Ingreso obtenido (S/)",
                    backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                    borderColor: "#FF9C00",
                    data: ${empleadoIngresosDinero}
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
            indexAxis: 'y',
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
	<div class="card shadow mb-4 rounded">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fa fa-pie-chart"></i> Top 5 ventas por empleado porcentaje
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseEmp" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseEmp">
			<div class="card-body">
				<div class="chart-pie pt-4 pb-2">
					<canvas id="chartPorcentajeEmpleado"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
    var delayed;
    var ctx = document.getElementById("chartPorcentajeEmpleado");
    var myLineChart = new Chart(ctx, {
        type: 'pie',
        data: {
            labels: ${empleadoIngresosNombre},
            datasets: [{
                    label: "Porcentaje de ventas (%)",
                    backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                    borderColor: "#FF9C00",
                    hoverOffset: 4,
                    data: ${empleadoIngresosPorcentaje}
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