<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<div class="col-xl-6 col-lg-6">
	<div class="card shadow mb-4">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fas fa-chart-line"></i> Ventas por categoria
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseCat" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseCat">
			<div class="card-body">
				<div class="chart-area">
					<canvas id="chartCantidadCategoria"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
var delayed;
var ctx = document.getElementById("chartCantidadCategoria");
var myLineChart = new Chart(ctx, {
    type: 'bar',
    data: {
        labels: ${categoriaCantidadNombre},
        datasets: [{
                label: "Cantidad vendida (#)",
                backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                borderColor: "#FF9C00",
                data: ${categoriaCantidadNumero}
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

<div class="col-xl-6 col-lg-6">
	<div class="card shadow mb-4">
		<div
			class="card-header py-3 d-flex flex-row align-items-center justify-content-between">
			<h6 class="m-0 font-weight-bold text-primary">
				<i class="fas fa-chart-line"></i> Ventas por subcategoria
			</h6>
			<button class="btn btn-outline-info" type="button" data-bs-toggle="collapse" 
				data-bs-target="#collapseCat" aria-expanded="false" aria-controls="collapseExample">
				<i class="fas fa-angle-down"></i>
			</button>
		</div>
		<div class="collapse show" id="collapseCat">
			<div class="card-body">
				<div class="chart-pie">
					<canvas id="chartCantidadSubcategoria"></canvas>
				</div>
			</div>
		</div>
	</div>
</div>

<script>
    var delayed;
    var ctx = document.getElementById("chartCantidadSubcategoria");
    var myLineChart = new Chart(ctx, {
        type: 'bar',
        data: {
            labels: ${subcategoriaCantidadNombre},
            datasets: [{
                    label: "Cantidad vendida (#)",
                    backgroundColor: ['#FAD089','#FF9C5B','#F5634A', '#ED303C', '#3B8183'],
                    borderColor: "#FF9C00",
                    data: ${subcategoriaCantidadNumero}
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