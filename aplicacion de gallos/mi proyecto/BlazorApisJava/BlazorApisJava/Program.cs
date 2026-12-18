using BlazorApisJava;
using BlazorApisJava.Services;
using Microsoft.AspNetCore.Components.Web;
using Microsoft.AspNetCore.Components.WebAssembly.Hosting;
using MudBlazor.Services;

var builder = WebAssemblyHostBuilder.CreateDefault(args);
builder.RootComponents.Add<App>("#app");
builder.RootComponents.Add<HeadOutlet>("head::after");
builder.Services.AddMudServices();

// Backend Java desplegado en Render (HTTPS)
builder.Services.AddScoped(sp =>
    new HttpClient { BaseAddress = new Uri("https://pepe-a8fm.onrender.com") });

// Registrar servicios
builder.Services.AddScoped<MadrillaService>();
builder.Services.AddScoped<PadrilloService>();
builder.Services.AddScoped<CamadasService>();
builder.Services.AddScoped<EntrenamientoService>();
builder.Services.AddScoped<InicioService>();
builder.Services.AddScoped<PollosService>();
builder.Services.AddScoped<PlantelService>();
builder.Services.AddScoped<ContactoService>();

await builder.Build().RunAsync();